package o1.adventure

import scala.collection.mutable.Map

class Area(var name: String, var description: String):

  private val neighbors = Map[String, Area]()
  private val items = Map[String, Item]()
  private val enemies = Map[String, Enemy]()
  private val npcs = Map[String, NPC]()

  def neighbor(direction: String) = this.neighbors.get(direction)

  def setNeighbor(direction: String, neighbor: Area) =
    this.neighbors += direction -> neighbor

  def setNeighbors(exits: Vector[(String, Area)]) =
    this.neighbors ++= exits

  def addItem(item: Item): Unit =
    this.items += item.name -> item

  def removeItem(name: String): Option[Item] =
    this.items.remove(name)

  def contains(name: String): Boolean =
    this.items.contains(name)

  def addEnemy(enemy: Enemy): Unit =
    this.enemies += enemy.name -> enemy

  def removeEnemy(name: String): Option[Enemy] =
    this.enemies.remove(name)

  def enemyExist(name: String): Boolean =
    this.enemies.contains(name)

  def getEnemy(name: String): Option[Enemy] =
    this.enemies.get(name)

  def addNPC(npc: NPC): Unit =
    this.npcs += npc.name -> npc

  def removeNPC(name: String): Option[NPC] =
    this.npcs.remove(name)

  def getNPC(name: String): Option[NPC] =
    this.npcs.get(name)

  def enemyNPC(name: String): Boolean =
    this.npcs.contains(name)

  private def itemsLine: String =
    if this.items.isEmpty then ""
    else s"\nYou see here: ${this.items.keys.mkString(" ")}"

  private def enemiesLine: String =
    if this.enemies.isEmpty then ""
    else s"\nYou see here: ${this.enemies.keys.mkString(" ")}"

  private def npcLine: String =
    if this.npcs.isEmpty then ""
    else s"\nYou see here: ${this.npcs.keys.mkString(" ")}"
  
  def fullDescription: String =
    val exitList = "\n\nExits available: " + this.neighbors.keys.mkString(" ")
    this.description + itemsLine + enemiesLine + exitList + npcLine

  override def toString =
    this.name + ": " + this.description.replaceAll("\n", " ").take(150)

end Area