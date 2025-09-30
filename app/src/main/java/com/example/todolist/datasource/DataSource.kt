package com.example.todolist.datasource

import com.example.todolist.model.Tarefa
import com.google.firebase.firestore.FirebaseFirestore

class DataSource() {

    private val db = FirebaseFirestore.getInstance()

    fun salvarTarefa(tarefa: String, descricao: String, prioridade: Int) {

        val tarefaMap = hashMapOf(
            "tarefa" to tarefa,
            "descricao" to descricao,
            "prioridade" to prioridade
        )

        db.collection("tarefas").document(tarefa).set(tarefaMap)
            .addOnCompleteListener { }
            .addOnFailureListener { }
    }

    fun listarTarefas(){

        val listaTarefas: MutableList<Tarefa> = mutableListOf()
        db.collection("tarefas").get().addOnCompleteListener { querySnapshot ->
            if (querySnapshot.isSuccessful) {
                for (document in querySnapshot.result) {

                }
            }
        }
    }
}