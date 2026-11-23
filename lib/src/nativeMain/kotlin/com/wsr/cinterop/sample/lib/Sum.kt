package com.wsr.cinterop.sample.lib

import com.wsr.cinterop.sample.lib.com_wsr_cinterop_sample_lib_sum
import kotlinx.cinterop.CPointer
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.FloatVarOf
import kotlinx.cinterop.Pinned
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.usePinned

@OptIn(ExperimentalForeignApi::class)
fun sum(values: FloatArray): Float = values.usePinned { pinned: Pinned<FloatArray> ->
    val ptr: CPointer<FloatVarOf<Float>> = pinned.addressOf(0)
    com_wsr_cinterop_sample_lib_sum(ptr, values.size)
}
