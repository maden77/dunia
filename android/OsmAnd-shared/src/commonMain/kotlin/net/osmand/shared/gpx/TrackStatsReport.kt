package net.osmand.shared.gpx

data class TrackStatEntry(
	val key: String,
	val label: String,
	val value: String,
	val unit: String
)

/**
 * Small, dependency-free CSV summary for recorded/imported tracks. It uses only the
 * statistics already available to the free track record and does not unlock any paid
 * Maps+/OsmAnd Pro feature.
 */
object TrackStatsReport {

	private const val CSV_HEADER = "key,label,value,unit"

	fun build(analysis: GpxTrackAnalysis, trackName: String?): List<TrackStatEntry> {
		val entries = mutableListOf<TrackStatEntry>()
		entries += entry("name", "Track name", trackName.orEmpty(), "")
		entries += entry("points", "Track points", analysis.points.toString(), "count")
		entries += entry("waypoints", "Waypoints", analysis.wptPoints.toString(), "count")
		if (analysis.totalTracks > 0) {
			entries += entry("tracks", "Track segments", analysis.totalTracks.toString(), "count")
		}
		if (analysis.totalDistance > 0f) {
			entries += entry("total_distance_m", "Total distance", num(analysis.totalDistance), "m")
		}
		if (analysis.totalDistanceMoving > 0f) {
			entries += entry("moving_distance_m", "Moving distance", num(analysis.totalDistanceMoving), "m")
		}
		if (analysis.timeSpan > 0L) {
			entries += entry("time_span_s", "Time span", (analysis.timeSpan / 1000L).toString(), "s")
		}
		if (analysis.timeMoving > 0L) {
			entries += entry("moving_time_s", "Moving time", (analysis.timeMoving / 1000L).toString(), "s")
		}
		if (analysis.avgSpeed > 0f) {
			entries += entry("avg_speed_ms", "Average speed", num(analysis.avgSpeed), "m/s")
		}
		if (analysis.maxSpeed > 0f) {
			entries += entry("max_speed_ms", "Maximum speed", num(analysis.maxSpeed), "m/s")
		}
		if (analysis.minSpeed > 0f && analysis.minSpeed < Float.MAX_VALUE) {
			entries += entry("min_speed_ms", "Minimum speed", num(analysis.minSpeed), "m/s")
		}
		if (analysis.isElevationSpecified()) {
			if (analysis.maxElevation > -100.0) {
				entries += entry("max_elevation_m", "Maximum elevation", num(analysis.maxElevation.toFloat()), "m")
			}
			if (analysis.minElevation < 90000.0) {
				entries += entry("min_elevation_m", "Minimum elevation", num(analysis.minElevation.toFloat()), "m")
			}
			if (analysis.avgElevation > 0.0) {
				entries += entry("avg_elevation_m", "Average elevation", num(analysis.avgElevation.toFloat()), "m")
			}
			if (analysis.diffElevationUp > 0.0) {
				entries += entry("ascent_m", "Total ascent", num(analysis.diffElevationUp.toFloat()), "m")
			}
			if (analysis.diffElevationDown > 0.0) {
				entries += entry("descent_m", "Total descent", num(analysis.diffElevationDown.toFloat()), "m")
			}
		}
		if (analysis.isTimeSpecified()) {
			entries += entry("start_time_ms", "Start time", analysis.startTime.toString(), "epoch ms")
			entries += entry("end_time_ms", "End time", analysis.endTime.toString(), "epoch ms")
		}
		analysis.locationStart?.let { point ->
			if (point.lat != 0.0 || point.lon != 0.0) {
				entries += entry("start_lat", "Start latitude", point.lat.toString(), "deg")
				entries += entry("start_lon", "Start longitude", point.lon.toString(), "deg")
			}
		}
		analysis.locationEnd?.let { point ->
			if (point.lat != 0.0 || point.lon != 0.0) {
				entries += entry("end_lat", "End latitude", point.lat.toString(), "deg")
				entries += entry("end_lon", "End longitude", point.lon.toString(), "deg")
			}
		}
		if (analysis.isHdopSpecified()) {
			entries += entry("min_hdop", "Minimum HDOP", num(analysis.minHdop.toFloat()), "m")
			entries += entry("max_hdop", "Maximum HDOP", num(analysis.maxHdop.toFloat()), "m")
		}
		return entries
	}

	fun toCsv(entries: List<TrackStatEntry>): String {
		val builder = StringBuilder(CSV_HEADER).append('\n')
		entries.forEach { entry ->
			builder.append(escape(entry.key))
				.append(',')
				.append(escape(entry.label))
				.append(',')
				.append(escape(entry.value))
				.append(',')
				.append(escape(entry.unit))
				.append('\n')
		}
		return builder.toString()
	}

	private fun entry(key: String, label: String, value: String, unit: String): TrackStatEntry {
		return TrackStatEntry(key, label, value, unit)
	}

	private fun num(value: Float): String {
		return if (value.isFinite()) value.toString() else ""
	}

	private fun escape(value: String): String {
		val needsQuotes = value.any { it == ',' || it == '"' || it == '\n' || it == '\r' }
		if (!needsQuotes) {
			return value
		}
		return "\"" + value.replace("\"", "\"\"") + "\""
	}
}
