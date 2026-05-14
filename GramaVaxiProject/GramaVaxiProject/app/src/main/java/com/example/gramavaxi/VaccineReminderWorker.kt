package com.example.gramavaxi

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters

class VaccineReminderWorker(
    context: Context,
    workerParams: WorkerParameters
) : Worker(context, workerParams) {

    override fun doWork(): Result {
        println("Vaccination Reminder Triggered")
        return Result.success()
    }
}