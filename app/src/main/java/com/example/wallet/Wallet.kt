package com.example.wallet

import kotlin.math.min

class Wallet {
    fun setBalance(savedD: Int, savedS: Int, savedLb: Int) {
        d = savedD
        s = savedS
        lb = savedLb
    }
    var d: Int = 0  // Пфенниги (1 шиллинг = 12 пфеннигов)
        private set
    var s: Int = 0  // Шиллинги (1 фунт = 20 шиллингов)
        private set
    var lb: Int = 0 // Фунты (1 фунт = 240 пфеннигов)
        private set

    fun getTotalInPhenings(): Int = d + s * 12 + lb * 240

    fun addMoney(addD: Int = 0, addS: Int = 0, addLb: Int = 0): String {
        if (addD < 0 || addS < 0 || addLb < 0) {
            return "Нельзя добавить отрицательное количество монет"
        }
        d += addD
        s += addS
        lb += addLb
        return "Монеты добавлены"
    }

    fun removeMoney(remD: Int = 0, remS: Int = 0, remLb: Int = 0): String {
        if (remD < 0 || remS < 0 || remLb < 0) {
            return "Некорректная сумма"
        }

        val totalCostInD = remD + remS * 12 + remLb * 240
        if (getTotalInPhenings() < totalCostInD) {
            return "Недостаточно средств в кошельке"
        }

        var needD = remD
        var needS = remS
        var needLb = remLb

        // 1. Списываем имеющиеся монеты
        val payLb = min(lb, needLb)
        lb -= payLb
        needS += (needLb - payLb) * 20

        val payS = min(s, needS)
        s -= payS
        needD += (needS - payS) * 12

        // 2. Размениваем крупные монеты на сдачу, если не хватает пфеннигов
        while (d < needD) {
            if (s > 0) {
                s -= 1
                d += 12
            } else if (lb > 0) {
                lb -= 1
                s += 19
                d += 12
            }
        }

        d -= needD
        return "Оплата прошла успешно"
    }

    fun convertToPhening(convLb: Int = 0, convS: Int = 0): String {
        if (convLb < 0 || convS < 0 || lb < convLb || s < convS) {
            return "Недостаточно средств для конвертации"
        }
        s -= convS
        lb -= convLb
        d += (convS * 12 + convLb * 240)
        return "Конвертировано в пфенниги"
    }

    fun convertToPound(convS: Int = 0, convD: Int = 0): String {
        if (convS < 0 || convD < 0 || s < convS || d < convD) {
            return "Недостаточно средств для конвертации"
        }

        val totalInD = convS * 12 + convD
        val newPounds = totalInD / 240
        if (newPounds == 0) {
            return "Суммы недостаточно даже для 1 фунта"
        }

        val costInD = newPounds * 240
        val spendS = min(convS, costInD / 12)
        val spendD = costInD - (spendS * 12)

        s -= spendS
        d -= spendD
        lb += newPounds
        return "Получено фунтов: $newPounds"
    }

    fun convertToShilling(convD: Int = 0, convLb: Int = 0): String {
        if (convD < 0 || convLb < 0 || d < convD || lb < convLb) {
            return "Недостаточно средств для конвертации"
        }

        val shillingsFromD = convD / 12
        d -= shillingsFromD * 12
        lb -= convLb
        s += shillingsFromD + convLb * 20
        return "Конвертировано в шиллинги"
    }
}
