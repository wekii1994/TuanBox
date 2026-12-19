/*
 * This file is part of YumeBox.
 *
 * YumeBox is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as
 * published by the Free Software Foundation, either version 3 of the
 * License.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program. If not, see <https://www.gnu.org/licenses/>.
 *
 * Copyright (c)  YumeYucca 2025 - Present
 *
 */

package com.github.yumeyucca.yumebox.data.model

import com.github.yumeyucca.yumebox.core.model.RemoteProtocol

/**
 * A dashboard the Sub-Store panel can host.
 *
 * The selection is persisted as [ordinal] (`FeatureStore.selectedPanelType`), so entries must never be reordered or
 * removed without migrating the stored value.
 */
private const val BUNDLED_ZASHBOARD_HOST_VALUE = "zashboard.local"

enum class SubStorePanel(
    val displayName: String,
    private val host: String,
) {
    Zashboard("Zashboard", BUNDLED_ZASHBOARD_HOST_VALUE),
    MetaCubeX("MetaCubeXD", "metacubex.github.io/metacubexd"),
    Yacd("Yacd", "yacd.haishan.me");

    val isBundled: Boolean
        get() = this == Zashboard

    fun url(protocol: RemoteProtocol = RemoteProtocol.HTTPS): String =
        if (isBundled) BUNDLED_ZASHBOARD_URL else "${protocol.scheme}://$host"

    companion object {
        const val BUNDLED_ZASHBOARD_HOST = BUNDLED_ZASHBOARD_HOST_VALUE
        const val BUNDLED_ZASHBOARD_URL = "http://$BUNDLED_ZASHBOARD_HOST_VALUE"

        fun fromIndex(index: Int): SubStorePanel? = entries.getOrNull(index)
    }
}
