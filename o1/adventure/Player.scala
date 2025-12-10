package o1.adventure

import scala.collection.mutable.Map

class Player(startingArea: Area):

  private var currentLocation = startingArea
  private var quitCommandGiven = false
  private val possessions = Map[String, Item]()
  private val enemy = Map[String, Enemy]()

  var isDead: Boolean = false

  var secondLife: Int = 0

  def hasQuit = this.quitCommandGiven

  def location = this.currentLocation

  def go(direction: String) =
    val destination = this.location.neighbor(direction)
    this.currentLocation = destination.getOrElse(this.currentLocation)
    if destination.isDefined then s"You go $direction." else s"You can't go $direction."

  def rest() =
    "You rest for a while. Better get a move on, though."

  def quit() =
    this.quitCommandGiven = true
    ""

  def inventory: String =
    if possessions.isEmpty then "You are empty-handed."
    else "You are carrying:\n" + possessions.keys.mkString("\n")

  def has(item: Item): Boolean =
    this.possessions.values.toSet.contains(item)

  def get(name: String): String =
    this.location.removeItem(name) match
      case Some(item) =>
        possessions += name -> item
        s"You pick up the $name."
      case None =>
        s"There is no $name here to pick up."

  def drop(name: String): String =
    possessions.remove(name) match
      case Some(item) =>
        this.location.addItem(item)
        s"You drop the $name."
      case None =>
        "You don't have that!"

  def use(name: String): String =
    possessions.get(name) match {
      case None => "You don't have that!"
      case Some(item) =>
        if item.name == "remembrance of the omen king" then
          possessions.remove(name)
          val Regal_Omen_Bairn = new Item("regal omen bairn", "Worshiping the statue of the abandoned, omened child releases its cursed spirit to attack enemies.")
          possessions += (Regal_Omen_Bairn.name -> Regal_Omen_Bairn)
          "You have used the Remembrance of the Omen King and obtained the Regal Omen Bairn."
        else
          "you can't use it!"
    }

  def examine(name: String): String =
    possessions.get(name) match
      case Some(item) =>
        s"You look closely at the ${item.name}.\n${item.description}"
      case None =>
        "If you want to examine something, you need to pick it up first."

  def observe(name: String): String =
    this.location.getNPC(name) match
      case Some(npc) =>
        s"You are observing ${npc.name}.\n${npc.description}"
      case None =>
        this.location.getEnemy(name) match
          case Some(enemy) =>
           s"You are observing ${enemy.name}.\n${enemy.description}"
          case None =>
           s"There is no '$name' here."

  def talk(name: String): String =
    if name.isEmpty then
      "Talk to whom?"
    else
      this.location.getNPC(name) match
        case None =>
          s"There is no $name here."
        case Some(npc) =>
          if this.secondLife > 0 then
            s"${npc.name} says: Tarnished, I've already given you a second chance. Please continue your way."
          else
            this.secondLife += 1
            this.location.removeNPC(name)
            s"${npc.name} says: Tarnished, I shall grant you sanctuary. Please continue your fight\nYou feel a strange power... You gained a second life!"


  def fight(name: String): String =
    this.location.getEnemy(name) match
      case None =>
        s"There is no $name here."
      case Some(enemy) =>
        val canDefeat =
          enemy.required_items.forall(requiredItem =>
            this.possessions.values.exists(_.name == requiredItem.name))
        if canDefeat then
          for dropped <- enemy.dropped_items do
            this.location.addItem(dropped)
          this.location.removeEnemy(name)
          s"You defeated ${enemy.name}!"
        else if this.secondLife > 0 then
          this.secondLife -= 1
          "You've been defeated... But now you should cherish your second chance."
        else
          this.isDead = true
          "The enemy has defeated you.\nYou died"

  def help(): String =
    "Available commands:\ngo - move to another area (eg, go front)   rest - rest for a while\ninventory - check the things you carried   get - pick up items you find" +
    "\ndrop - drop item   use - use item(not every item can be used!)\nexamine - read the Detailed Introduction of items   observe - get the npc and enemies's description" +
    "\nfight - fight with enemy (eg, fight margit, the fell omen. NOTE!!! SOME ENEMIES MIGHT TOO POWERFUL FOR YOU!   quit - quit the game" +
    "\ntalk - talk with npc(There may be unexpected rewards.）"

  override def toString = "Now at: " + this.location.name

end Player