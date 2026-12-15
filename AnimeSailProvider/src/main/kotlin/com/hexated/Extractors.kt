package com.hexated

import com.lagradost.cloudstream3.SubtitleFile
import com.lagradost.cloudstream3.app
import com.lagradost.cloudstream3.extractors.MixDrop
import com.lagradost.cloudstream3.utils.ExtractorApi
import com.lagradost.cloudstream3.utils.ExtractorLink
import com.lagradost.cloudstream3.utils.newExtractorLink

open class M4Upload2 : ExtractorApi() {
    override var name = "Mp4Upload"
    override var mainUrl = "https://mp4upload.com"

    override val requiresReferer = true
    private val idMatch = Regex("""mp4upload\.com/(embed-|)([A-Za-z0-9]*)""")
    override suspend fun getUrl(
        url: String,
        referer: String?,
        subtitleCallback: (SubtitleFile) -> Unit,
        callback: (ExtractorLink) -> Unit,
    ) {
        val realUrl = idMatch.find(url)?.groupValues?.get(2)?.let { id ->
            "$mainUrl/embed-$id.html"
        } ?: url
        val link = app.get(realUrl).document.select("video").attr("src")

        callback.invoke(
            newExtractorLink(
                name,
                name,
                link,
            ) {
                this.referer = url
                this.quality = quality
            }
        )
    }
}

class Miiiixdrop : MixDrop() {
    override var name = "Miiiixdrop"
    override var mainUrl = "https://miiiixdrop.net"
}