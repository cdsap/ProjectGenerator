package com.logic.xdl

import com.gradle.develocity.agent.gradle.DevelocityConfiguration
import org.gradle.api.initialization.Settings
import org.gradle.api.xdl.Reaction
import org.gradle.api.xdl.ReactionScope

class ScanReaction : Reaction<ScanSettings, Settings> {
    override fun on(data: ScanSettings, context: Settings, scope: ReactionScope) {
        context.pluginManager.apply("com.gradle.develocity")
        val config = context.extensions.getByType(DevelocityConfiguration::class.java)
        val server = data.server().orNull
        if (server == null) {
            config.buildScan.termsOfUseUrl.set("https://gradle.com/terms-of-service")
            config.buildScan.termsOfUseAgree.set("yes")
        } else {
            config.server.set(server)
        }
        config.buildScan.uploadInBackground.set(false)
        context.pluginManager.apply("com.gradle.common-custom-user-data-gradle-plugin")
    }
}
