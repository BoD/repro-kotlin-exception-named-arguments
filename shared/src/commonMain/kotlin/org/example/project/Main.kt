package org.example.project

fun main() {
  throw Exception(message = "message", cause = Exception())
}
