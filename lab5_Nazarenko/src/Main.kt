//// зад 1
//class Hero {
//    var name: String = "Неизвестный"
//    var gender: String = "Не указан"
//    var role: String = "Бродяга"
//    var hp: Int = 100
//    var mp: Int = 50
//    var level: Int = 1
//    var element: String = "Нет"
//}
//
//fun main() {
//    val naruto = Hero()
//    naruto.name = "Наруто Узумаки"
//    naruto.gender = "Мужской"
//    naruto.role = "Хокаге"
//    naruto.hp = 200
//    naruto.mp = 150
//
//    println("Имя: ${naruto.name} \nПол: ${naruto.gender} \nКласс: ${naruto.role} \nЗдоровье: ${naruto.hp} \nМана: ${naruto.mp}")
//}
//
//// зад 2
//class Hero {
//    var name: String = "Неизвестный"
//    var gender: String = "Не указан"
//    var role: String = "Бродяга"
//    var hp: Int = 100
//    var mp: Int = 50
//    var level: Int = 1
//    var element: String = "Нет"
//
//    fun sayHello() {
//        println("Я – $name, мой путь только начинается!")
//    }
//
//    fun showStats() {
//        println("Имя: $name | Класс: $role | HP: $hp | MP: $mp | Level: $level | Element: $element")
//    }
//
//    fun meditate() {
//        println("$name медитирует...")
//        mp += 20
//        println("Мана восстановлена! Текущая мана: $mp")
//    }
//
//    fun takeDamage() {
//        println("$name получает урон!")
//        hp -= 10
//        println("Осталось здоровья: $hp")
//    }
//
//    fun castSpell() {
//        if (mp >= 10) {
//            println("$name применяет магию!")
//            mp -= 10
//            println("Потрачено 10 маны. Осталось маны: $mp")
//        } else {
//            println("Недостаточно маны для применения заклинания!")
//        }
//    }
//
//    fun heal() {
//        if (mp >= 10) {
//            println("$name лечится!")
//            hp += 10
//            mp -= 10
//            println("Восстановлено 10 здоровья. Здоровье: $hp, Мана: $mp")
//        } else {
//            println("Недостаточно маны! У вас только $mp.")
//        }
//    }
//}
//
//fun main() {
//    val hero = Hero()
//    hero.sayHello()
//    hero.showStats()
//    hero.meditate()
//    hero.takeDamage()
//
//    for (i in 1..10) {
//        hero.castSpell()
//    }
//    hero.heal()
//}
//
//// зад 3
//class Hero {
//    var name: String = "Неизвестный"
//    var gender: String = "Не указан"
//    var role: String = "Бродяга"
//    var hp: Int = 100
//    var mp: Int = 50
//    var level: Int = 1
//    var element: String = "Нет"
//
//    fun greet(name: String) {
//        println("Привет, $name!")
//    }
//
//    fun takeDamage(amount: Int) {
//        println("$name получает $amount урона!")
//        hp -= amount
//        if (hp < 0) hp = 0
//        println("Осталось здоровья: $hp")
//        if (hp == 0) {
//            die()
//        }
//    }
//
//    fun die() {
//        println("Герой умер")
//    }
//}
//
//class Enemy {
//    var name: String = "Враг"
//    var hp: Int = 50
//}
//
//// зад 4
//class Hero {
//    var name: String = "Неизвестный"
//    var gender: String = "Не указан"
//    var role: String = "Бродяга"
//    var hp: Int = 100
//    var mp: Int = 50
//    var level: Int = 1
//    var element: String = "Нет"
//
//    fun attack(enemy: Enemy, damage: Int) {
//        println("$name атакует врага ${enemy.name}!")
//        enemy.takeDamage(amount = damage)
//    }
//}
//
//class Enemy {
//    var name: String = "Враг"
//    var hp: Int = 50
//    var element: String = "Огонь"
//
//    fun takeDamage(amount: Int) {
//        println("$name получает $amount урона!")
//        hp -= amount
//        if (hp < 0) hp = 0
//        println("Осталось HP врага: $hp")
//    }
//}
//
//fun main() {
//    val naruto = Hero()
//    naruto.name = "Наруто"
//    naruto.role = "Шиноби"
//    naruto.element = "Ветер"
//
//    val orochimaru = Enemy()
//    orochimaru.name = "Орочимару"
//
//    naruto.showStats()
//    println("Наруто увидел врага ${orochimaru.name}! Его здоровье - ${orochimaru.hp}")
//    naruto.attack(enemy = orochimaru, damage = 25)
//}
//
//// зад 5
//class Hero {
//    var name: String = "Неизвестный"
//    var gender: String = "Не указан"
//    var role: String = "Бродяга"
//    var hp: Int = 100
//    var mp: Int = 50
//    var level: Int = 1
//    var element: String = "Нет"
//
//    fun castSpellOn(enemy: Enemy, spellName: String, damage: Int) {
//        println("$name использует заклинание '$spellName' против ${enemy.name}!")
//
//        if (element == enemy.element) {
//            println("Стихии совпадают! Урон снижен.")
//            val reducedDamage = damage / 2
//            enemy.takeDamage(amount = reducedDamage)
//        } else {
//            enemy.takeDamage(amount = damage)
//        }
//
//        mp -= 10
//        if (mp < 0) mp = 0
//        println("Осталось маны: $mp")
//    }
//
//    fun duel(opponent: Hero) {
//        println("Дуэль между $name и ${opponent.name} начинается!")
//
//        println("$name атакует первым!")
//        opponent.takeDamage(amount = 15)
//
//        println("${opponent.name} отвечает!")
//        this.takeDamage(amount = 15)
//
//        println("Дуэль завершена.")
//        println("Состояние героев:")
//        this.showStats()
//        opponent.showStats()
//    }
//
//    fun showStats() {
//        println("Имя: $name | Класс: $role | HP: $hp | MP: $mp | Level: $level | Element: $element")
//    }
//
//    fun takeDamage(amount: Int) {
//        println("$name получает $amount урона!")
//        hp -= amount
//        if (hp < 0) hp = 0
//        println("Осталось здоровья: $hp")
//        if (hp == 0) {
//            die()
//        }
//    }
//
//    fun die() {
//        println("Герой умер")
//    }
//}
//
//class Enemy {
//    var name: String = "Враг"
//    var hp: Int = 50
//    var element: String = "Огонь"
//
//    fun takeDamage(amount: Int) {
//        println("$name получает $amount урона!")
//        hp -= amount
//        if (hp < 0) hp = 0
//        println("Осталось HP врага: $hp")
//    }
//}
//
//fun main() {
//    val naruto = Hero()
//    naruto.name = "Наруто"
//    naruto.role = "Шиноби"
//    naruto.element = "Ветер"
//    naruto.mp = 100
//
//    val kakashi = Hero()
//    kakashi.name = "Какаши"
//    kakashi.role = "Шиноби"
//    kakashi.element = "Молния"
//    kakashi.mp = 100
//
//    val orochimaru = Enemy()
//    orochimaru.name = "Орочимару"
//    orochimaru.element = "Ветер"
//
//    naruto.castSpellOn(enemy = orochimaru, spellName = "Расенган", damage = 30)
//    naruto.duel(opponent = kakashi)
//}
//
//// зад 6
//class Quest {
//    var title: String = "Безымянное задание"
//    var duration: Int = 1
//    var reward: Int = 100
//    var difficulty: String = "Лёгкий"
//
//    fun printInfo() {
//        println("Название квеста: ${this.title} Время выполнения: ${this.duration} Награда: ${this.reward} золотых Уровень сложности: ${this.difficulty}")
//    }
//
//    fun init(title: String, duration: Int, reward: Int, difficulty: String) {
//        this.title = title
//        this.duration = duration
//        this.reward = reward
//        this.difficulty = difficulty
//    }
//}
//
//fun main() {
//    val quest = Quest()
//
//    print("Введите название квеста: ")
//    val title = readln()
//    print("Введите время выполнения (в часах): ")
//    val duration = readln().toInt()
//    print("Введите награду (в монетах): ")
//    val reward = readln().toInt()
//    print("Введите уровень сложности: ")
//    val difficulty = readln()
//
//    quest.init(title, duration, reward, difficulty)
//    quest.printInfo()
//}
//
//// зад 7
//class Quest {
//    var title: String = "Безымянное задание"
//    var duration: Int = 1
//    var reward: Int = 100
//    var difficulty: String = "Лёгкий"
//
//    fun printInfo() {
//        println("Название квеста: ${this.title} Время выполнения: ${this.duration} Награда: ${this.reward} золотых Уровень сложности: ${this.difficulty}")
//    }
//
//    fun init(title: String, duration: Int, reward: Int, difficulty: String) {
//        this.title = title
//        this.duration = duration
//        this.reward = reward
//        this.difficulty = difficulty
//    }
//}
//
//fun main() {
//    val quests = mutableListOf<Quest>()
//
//    for (i in 1..3) {
//        println("Добавим квест #$i")
//        val q = Quest()
//        print("Название: ")
//        val title = readln()
//        print("Время (ч): ")
//        val duration = readln().toInt()
//        print("Награда: ")
//        val reward = readln().toInt()
//        print("Сложность: ")
//        val difficulty = readln()
//
//        q.init(title, duration, reward, difficulty)
//        quests.add(q)
//        println()
//    }
//
//    println("Все доступные квесты:")
//    for (q in quests) {
//        q.printInfo()
//    }
//}

//самостоятельные
//class Weapon {
//    var name: String = "Оружие"
//    var damage: Int = 10
//    var durability: Int = 100
//    var type: String = "Обычное"
//
//    fun showInfo() {
//        println("Название: $name")
//        println("Урон: $damage")
//        println("Прочность: $durability")
//        println("Тип: $type")
//    }
//
//    fun use() {
//        if (durability <= 0) {
//            println("Оружие сломано!")
//        } else {
//            durability -= 10
//            if (durability <= 0) {
//                println("Оружие сломано!")
//            }
//        }
//    }
//
//    fun upgrade(bonus: Int) {
//        damage += bonus
//    }
//}
//
//class Student(val name: String, var age: Int) {
//    init {
//        println("Создан студент")
//    }
//
//    fun introduce() {
//        println("Меня зовут $name, мне $age лет")
//    }
//
//    fun haveBirthday() {
//        println("$name празднует день рождения! Теперь ему ${age + 1} лет")
//        age += 1
//    }
//}
//
//class Group(val groupName: String) {
//    val students = mutableListOf<Student>()
//
//    init {
//        println("Создана группа")
//    }
//
//    fun addStudent(student: Student) {
//        students.add(student)
//        println("Студент ${student.name} добавлен в группу $groupName")
//    }
//
//    fun listStudents() {
//        println("\nСтуденты группы $groupName:")
//        for (student in students) {
//            student.introduce()
//        }
//    }
//
//    fun celebrateBirthdays() {
//        println("\nВ группе $groupName празднуют дни рождения!")
//        for (student in students) {
//            student.haveBirthday()
//        }
//    }
//}
//
//class GeometryCalculator {
//    fun rectangleInfo(a: Int, b: Int) {
//        val perimeter = 2 * (a + b)
//        val area = a * b
//        println("Прямоугольник $a x $b:")
//        println("Периметр: $perimeter")
//        println("Площадь: $area")
//        if (perimeter == area) {
//            println("Удивительно! Периметр равен площади!")
//        }
//    }
//
//    fun triangleInfo(a: Int, b: Int, c: Int) {
//        val perimeter = a + b + c
//        val isRightTriangle = (a * a + b * b == c * c) || (a * a + c * c == b * b) || (b * b + c * c == a * a)
//        println("Треугольник со сторонами: $a, $b, $c")
//        if (isRightTriangle) {
//            println("Это прямоугольный треугольник!")
//        } else {
//            println("Это не прямоугольный треугольник")
//        }
//        println("Периметр: $perimeter")
//    }
//
//    fun circleInfo(radius: Int) {
//        val length = 2 * 3.14 * radius
//        val area = 3.14 * radius * radius
//        println("Окружность с радиусом $radius:")
//        println("Длина окружности: $length")
//        println("Площадь круга: $area")
//    }
//}
//
//fun main() {
//    println("=== Задание 1 ===")
//    val sword = Weapon()
//    sword.name = "Меч"
//    sword.showInfo()
//    sword.use()
//    sword.upgrade(5)
//    sword.showInfo()
//
//    println("\n=== Задание 2 ===")
//    val student1 = Student("Денис", 18)
//    student1.introduce()
//    student1.haveBirthday()
//
//    println("\n=== Задание 3 ===")
//    val student2 = Student("Алексей", 18)
//    val student3 = Student("Валентин", 18)
//    val group = Group("ИСП-233")
//    group.addStudent(student2)
//    group.addStudent(student3)
//    group.listStudents()
//    group.celebrateBirthdays()
//    group.listStudents()
//
//    println("\n=== Задание 4 ===")
//    val calc = GeometryCalculator()
//    println("== ПРЯМОУГОЛЬНИКИ ==")
//    calc.rectangleInfo(4, 5)
//    calc.rectangleInfo(3, 6)
//    println("\n== ТРЕУГОЛЬНИКИ ==")
//    calc.triangleInfo(3, 4, 5)
//    calc.triangleInfo(5, 5, 5)
//    calc.triangleInfo(2, 3, 4)
//    println("\n== ОКРУЖНОСТИ ==")
//    calc.circleInfo(5)
//    calc.circleInfo(10)
//}