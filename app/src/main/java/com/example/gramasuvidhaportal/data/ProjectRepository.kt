package com.example.gramasuvidhaportal.data

data class ProjectData(
    val id: String,
    val title: String,
    val progress: Int,
    val budget: String,
    val date: String,
    val status: String, // "Ongoing", "Completed", "Pending"
    val category: String = "Other",
    val imageUrl: String
)

object ProjectRepository {
    // Exact counts to match the image requirements: 60 Ongoing, 45 Completed, 15 Pending (Total 120)
    val projects: List<ProjectData> = buildList {
        // Ongoing Projects (60)
        repeat(60) { i ->
            add(ProjectData(
                id = "OG$i",
                title = if (i == 0) "Main Road Repair" else "Ongoing Infrastructure ${i + 1}",
                progress = if (i == 0) 50 else (10..90).random(),
                budget = "12,50,000",
                date = "15 Jan 2024",
                status = "Ongoing",
                category = "Road Repair",
                imageUrl = "https://picsum.photos/seed/road${i}/400/300"
            ))
        }
        // Completed Projects (45)
        repeat(45) { i ->
            add(ProjectData(
                id = "CP$i",
                title = "Completed Project ${i + 1}",
                progress = 100,
                budget = "8,50,000",
                date = "10 Dec 2023",
                status = "Completed",
                category = "Other",
                imageUrl = "https://picsum.photos/seed/comp${i}/400/300"
            ))
        }
        // Pending Projects (15)
        repeat(15) { i ->
            add(ProjectData(
                id = "PN$i",
                title = "Pending Project ${i + 1}",
                progress = 0,
                budget = "4,20,000",
                date = "05 May 2024",
                status = "Pending",
                category = "Other",
                imageUrl = "https://picsum.photos/seed/pend${i}/400/300"
            ))
        }
    }

    fun getTotalProjectsCount() = projects.size
    fun getOngoingProjectsCount() = projects.count { it.status == "Ongoing" }
    fun getCompletedProjectsCount() = projects.count { it.status == "Completed" }
    fun getPendingProjectsCount() = projects.count { it.status == "Pending" }
}
