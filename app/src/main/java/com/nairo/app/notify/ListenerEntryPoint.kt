package com.nairo.app.notify

import com.nairo.app.data.NotificationRepository
import com.nairo.app.sync.PushSyncEngine
import com.nairo.app.util.PaymentHintParser
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@EntryPoint
@InstallIn(SingletonComponent::class)
interface ListenerEntryPoint {
    fun notificationRepository(): NotificationRepository
    fun pushSyncEngine(): PushSyncEngine
    fun paymentHintParser(): PaymentHintParser
}
