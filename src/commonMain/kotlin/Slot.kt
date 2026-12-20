package schedule
data class Slot(val start:Long,val end:Long) {
    init { require(start<end) }
    fun overlaps(other:Slot) = start<other.end && other.start<end
}
