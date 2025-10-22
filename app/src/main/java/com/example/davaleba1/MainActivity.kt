package com.example.davaleba1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}

open class Account(val accountNumber: String = "", val ownerName: String = "" , private var balance: Double = 0.0){
    fun getBalance(): Double{
        return balance
    }
    fun deposit(amount: Double){
        if (amount>0) {
            balance += amount
            println("tqven sheitanet $amount fulis erteuli")
        }

    }
    open fun withdraw(amount: Double){
        if (amount>0 && balance>=amount) {
            balance -= amount
            println("tqven gamoitanet $amount fulis erteuli")
        }
    }
    fun printInfo(){
        println("Angarishis nomeri: $accountNumber\nMflobeli: $ownerName\nBalansi: $balance")
    }
}
open class SavingsAccount(accountNumber: String, ownerName: String, balance: Double = 0.0) : Account(accountNumber,ownerName,balance){
    override fun withdraw(amount: Double) {
        if (amount<500){
            super.withdraw(amount)
        }
        else{
            println("Mititebuli tanxis raodenoba agemateba limits")
        }
    }

}
open class VIPAccount(accountNumber: String, ownerName: String, balance: Double = 0.0, val transactionFee: Double = 2.0) : Account(accountNumber,ownerName,balance){
    override fun withdraw(amount: Double) {
        val totalAmount=amount+transactionFee
        val accBalance = getBalance()
        if (totalAmount<accBalance) {
            super.withdraw(totalAmount)
        }
        else{
            println("Operacia ver shesrulda arasakmarisi tanxis gamo")
        }
    }
}
fun main(){
    val acc1 = SavingsAccount("S101", "გიორგი გ.")
    val acc2 = VIPAccount("V202", "მარიამი ა.")
    acc1.deposit(1000.0)
    acc1.withdraw(300.0)
    acc1.withdraw(600.0)
    acc2.deposit(1000.0)
    acc2.withdraw(50.0)
    acc2.printInfo()
    val accounts: List<Account> = listOf(acc1, acc2)
    for (account in accounts) {
        account.deposit(50.0)
        account.printInfo()
    }
}
