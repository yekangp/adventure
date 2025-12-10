package o1.adventure

class Enemy (val name: String, val description: String, val required_items: Set[Item], val dropped_items: Set[Item]):

  override def toString = this.name

end Enemy


