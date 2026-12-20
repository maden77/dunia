package net.osmand.plus.track.helpers;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import net.osmand.plus.OsmandApplication;
import net.osmand.plus.R;
import net.osmand.plus.activities.MapActivity;
import net.osmand.plus.mapcontextmenu.other.ShareMenu;
import net.osmand.shared.gpx.GpxFile;
import net.osmand.shared.gpx.GpxTrackAnalysis;
import net.osmand.shared.gpx.TrackStatsReport;
import net.osmand.util.Algorithms;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public final class TrackStatsCsvExporter {

	private TrackStatsCsvExporter() {
	}

	@NonNull
	public static File export(@NonNull OsmandApplication app,
	                          @NonNull MapActivity activity,
	                          @NonNull GpxTrackAnalysis analysis,
	                          @Nullable GpxFile gpxFile) throws IOException {
		File dir = app.getExternalFilesDir("track-stats");
		if (dir == null) {
			dir = new File(app.getFilesDir(), "track-stats");
		}
		if (!dir.exists() && !dir.mkdirs()) {
			throw new IOException("Cannot create directory: " + dir.getAbsolutePath());
		}

		String baseName = "track-stats";
		if (gpxFile != null && !Algorithms.isEmpty(gpxFile.getPath())) {
			String fileName = new File(gpxFile.getPath()).getName();
			int dotIndex = fileName.lastIndexOf('.');
			if (dotIndex > 0) {
				fileName = fileName.substring(0, dotIndex);
			}
			if (!Algorithms.isEmpty(fileName)) {
				baseName = fileName;
			}
		}
		File file = new File(dir, baseName + "-stats.csv");
		String trackName = gpxFile != null && gpxFile.getMetadata() != null
				? gpxFile.getMetadata().getName() : null;
		String csv = TrackStatsReport.INSTANCE.toCsv(
				TrackStatsReport.INSTANCE.build(analysis, trackName));

		try (FileWriter writer = new FileWriter(file)) {
			writer.write(csv);
		}

		new ShareMenu.NativeShareDialogBuilder()
				.addFileWithSaveAction(file, app, activity, true)
				.setType("text/csv")
				.setChooserTitle(app.getString(R.string.track_stats_csv_export))
				.setExtraSubject(app.getString(R.string.track_stats_csv_export))
				.build(app);
		return file;
	}
}
