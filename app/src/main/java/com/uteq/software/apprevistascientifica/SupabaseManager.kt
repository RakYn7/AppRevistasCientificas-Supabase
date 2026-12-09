package com.uteq.software.apprevistascientifica

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

object SupabaseManager {

    private const val SUPABASE_URL = "https://xpqfbegmspildvauinlh.supabase.co"
    private const val SUPABASE_KEY = "sb_publishable_yxLTg9L913FIyF2r015oig_7ksmXC3A"

    val client = createSupabaseClient(
        supabaseUrl = SUPABASE_URL,
        supabaseKey = SUPABASE_KEY
    ) {
        install(Postgrest)
    }
}