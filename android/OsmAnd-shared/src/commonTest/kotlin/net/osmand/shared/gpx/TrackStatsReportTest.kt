package net.osmand.shared.gpx

import kotlin.test.Test
import kotlin.test.assertTrue

class TrackStatsReportTest {

	@Test
	fun buildCsvSummaryAndEscapeCommas() {
		val analysis = GpxTrackAnalysis().apply {
			points = 42
			wptPoints = 3
			totalDistance = 1234.5f
			timeSpan = 4_500_000L
			avgSpeed = 3.4f
			maxSpeed = 12.8f
			totalTracks = 2
		}

		val csv = TrackStatsReport.toCsv(TrackStatsReport.build(analysis, "Sumatra, trip"))

		assertTrue(csv.startsWith("key,label,value,unit\n"))
		assertTrue(csv.contains("points,Track points,42,count"))
		assertTrue(csv.contains("total_distance_m,Total distance,1234.5,m"))
		assertTrue(csv.contains("time_span_s,Time span,4500,s"))
		assertTrue(csv.contains("\"Sumatra, trip\""))
	}

	@Test
	fun omitsEmptyElevationWhenNoTerrainData() {
		val csv = TrackStatsReport.toCsv(TrackStatsReport.build(GpxTrackAnalysis(), null))

		assertTrue(!csv.contains("max_elevation_m"))
		assertTrue(!csv.contains("ascent_m"))
	}
}
