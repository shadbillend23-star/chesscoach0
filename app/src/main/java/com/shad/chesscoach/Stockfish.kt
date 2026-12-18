package com.shad.chesscoach

import android.content.Context
import java.io.File
import java.io.BufferedReader
import java.io.InputStreamReader

class Stockfish(private val context: Context) {

    private var process: Process? = null
    private var writer: java.io.OutputStreamWriter? = null
    private var reader: BufferedReader? = null

    fun start(): Boolean {
        return try {
            val engine = File(context.filesDir, "stockfish")
            context.assets.open("stockfish").use { input ->
                engine.outputStream().use { output ->
                    input.copyTo(output)
                }
            }
            engine.setExecutable(true)

            process = ProcessBuilder(engine.absolutePath).start()
            writer = java.io.OutputStreamWriter(process!!.outputStream)
            reader = BufferedReader(InputStreamReader(process!!.inputStream))

            send("uci")
            true
        } catch (e: Exception) {
            false
        }
    }

    fun send(command: String) {
        writer?.apply {
            write(command + "\n")
            flush()
        }
    }

    fun analyze(fen: String, depth: Int = 12): String {
        return try {
            send("position fen $fen")
            send("go depth $depth")

            val result = StringBuilder()
            while (true) {
                val line = reader?.readLine() ?: break
                result.append(line).append("\n")
                if (line.startsWith("bestmove")) break
            }
            result.toString()
        } catch (e: Exception) {
            "خطأ أثناء التحليل: ${e.message}"
        }
    }

    fun stop() {
        try {
            send("quit")
            process?.destroy()
        } catch (_: Exception) {
        }
    }
}
