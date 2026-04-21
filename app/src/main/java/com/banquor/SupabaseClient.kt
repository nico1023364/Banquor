package com.banquor

import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

object SupabaseClient {
    val client = createSupabaseClient(
        supabaseUrl = "https://yonyukbxfeysbsiixuyx.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6Inlvbnl1a2J4ZmV5c2JzaWl4dXl4Iiwicm9sZSI6ImFub24iLCJpYXQiOjE3NzY3MjM0MTEsImV4cCI6MjA5MjI5OTQxMX0.CkMfT4prTDHufK0F10uTxXS6I9NEyBaR0vkAmyZqY38"
    ) {
        install(Auth)
        install(Postgrest)
    }
}