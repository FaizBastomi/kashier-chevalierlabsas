package org.chevalierlabsas.kashier.home.data.datasource

import org.chevalierlabsas.kashier.home.domain.Item

interface DummyDataSource {
    fun getData(): List<Item>
}