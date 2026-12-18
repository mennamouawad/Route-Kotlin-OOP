import kotlin.math.sqrt

open class GeometricObject(
    var color: String = "white",
    var filled: Boolean = false
) {
    override fun toString(): String {
        return "GeometricObject(color='$color', filled=$filled)"
    }
}

class Triangle(
    var side1: Double = 1.0,
    var side2: Double = 1.0,
    var side3: Double = 1.0
) : GeometricObject() {

    fun getArea(): Double {
        val s = (side1 + side2 + side3) / 2.0
        return sqrt(s * (s - side1) * (s - side2) * (s - side3))
    }

    fun getPerimeter(): Double {
        return side1 + side2 + side3
    }

    override fun toString(): String {
        return "Triangle: side1 = $side1, side2 = $side2, side3 = $side3"
    }
}

class Rectangle(
    var width: Double = 1.0,
    var height: Double = 1.0
) : GeometricObject() {

    constructor(width: Double, height: Double, color: String, filled: Boolean) : this(width, height) {
        this.color = color
        this.filled = filled
    }

    fun getArea(): Double {
        return width * height
    }

    fun getPerimeter(): Double {
        return 2 * (width + height)
    }

    override fun toString(): String {
        return "Rectangle: height = $height, width = $width"
    }
}

fun main() {
    val triangle = Triangle(3.0, 4.0, 5.0)
    println(triangle)
    println("Triangle Area: ${triangle.getArea()}, Perimeter: ${triangle.getPerimeter()}")

    val rectangle = Rectangle(4.0, 6.0, "blue", true)
    println(rectangle)
    println("Rectangle Area: ${rectangle.getArea()}, Perimeter: ${rectangle.getPerimeter()}")
}
