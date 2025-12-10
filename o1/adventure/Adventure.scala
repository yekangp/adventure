package o1.adventure
import scala.util.Random

class Adventure:

  val title = "The Elden Ring"
  
  private val Grace       = Area("Site of Grace", "You are beside the grace. It's absolutely safe here.\nYou can see Stormveil Castle is in north, in front of you.")
  private val Castle_Gate = Area("Gate", "You stand before the gate, which is tall and dilapidated.\nAn ominous aura permeates the surroundings.")
  private val Path        = Area("Path", "The narrow path along the cliff's edge.\nPerhaps we could look for a crack to get into the castle?")
  private val Attic       = Area("Attic", "You slipped through the cracks in the wall into the attic.\nIt's pitch black here，and there's a window in east - maybe jump down from it?")
  private val Secret_Room = Area("Secret Room", "You fumbled your way into a small room.\nIt's even darker here...")
  private val Square      = Area("Square", "you arrived at the central square.")
  private val Church      = Area("church", "You have arrived at the church.\nVarious limbs hung from the ceiling.")
  private val Palace      = Area("palace", "The vast palace stood empty, save for a golden throne standing alone in the center.")
  
  private val engvall_the_knight_ashes     = Item("engvall the knight ashes", "You can summon his spirit to aid in battle.")
  private val lordsworns_straight_sword    = Item("lordsworns straight sword", "An elegant and lightweight straight sword capable of accurately striking an enemy's vital points.")
  private val regal_omen_bairn             = Item("regal omen bairn", "Worshiping the statue of the abandoned, omened child releases its cursed spirit to attack enemies.")
  private val remembrance_of_the_omen_king = Item("remembrance of the omen king", "The memories obtained after defeating the Omen King offer a glimpse into the tip of the iceberg of his abilities.")
  private val godricks_great_rune          = Item("godrick's great rune", "Fragments from the Middle Section of Elden Ring")
  
  
  private val melina = new NPC("melina", "A blonde girl who appeared to harbor no hostility.")
  private val npcAreas = Vector(Castle_Gate, Path, Church, Palace, Square, Secret_Room, Attic)
  private var npcAppear: Area = npcAreas(Random.nextInt(npcAreas.size))
  
  
  Grace      .setNeighbors(Vector("front" -> Castle_Gate, "left" -> Path ))
  Castle_Gate.setNeighbors(Vector("north" -> Square, "south" -> Grace ))
  Path       .setNeighbors(Vector("front" -> Attic, "back" -> Grace))
  Attic      .setNeighbors(Vector("jump" -> Square, "left" -> Secret_Room, "back" -> Path))
  Square     .setNeighbors(Vector("east" -> Church, "north" -> Palace, "south" -> Castle_Gate))
  Church     .setNeighbors(Vector("west" -> Square))
  Palace     .setNeighbors(Vector("South" -> Square))
  Secret_Room.setNeighbors(Vector("back" -> Attic))
  
  
  Castle_Gate.addEnemy(Enemy("margit, the fell omen", "A demon with horns sprouting from its head.\nPerhaps the castle's gatekeeper?",
    required_items = Set(lordsworns_straight_sword, engvall_the_knight_ashes),
    dropped_items  = Set(remembrance_of_the_omen_king)))
  
  Secret_Room.addEnemy(Enemy("banished knight engvall", "A masked knight clad in heavy armor wielding a massive axe.",
    required_items = Set(),
    dropped_items  = Set(engvall_the_knight_ashes)))
  
  Church     .addEnemy(Enemy("grafted scion", "With multiple appendages attached to its body, resembling a spider.",
    required_items = Set(engvall_the_knight_ashes),
    dropped_items  = Set(lordsworns_straight_sword)))
  
  Palace     .addEnemy(Enemy("godrick the grafted", "An old and ugly demigod grafted the head of a dragon onto his right arm.",
    required_items = Set(lordsworns_straight_sword, engvall_the_knight_ashes, regal_omen_bairn),
    dropped_items  = Set(godricks_great_rune)))
  
  npcAppear.addNPC(melina)
  
  private def moveNPC(): Unit =
    npcAppear.removeNPC(melina.name)
    npcAppear = npcAreas(Random.nextInt(npcAreas.size))
    npcAppear.addNPC(melina)
    
  def regalOmenBairn: Item = this.regal_omen_bairn


  val player = Player(Grace)

  var turnCount = 0

  val timeLimit = 60


  def isComplete: Boolean =
    this.player.has(godricks_great_rune)


  def isOver = this.isComplete || this.player.hasQuit || this.player.isDead

  def welcomeMessage = "Welcome to The Lands Between! In this game, you will play as a Tarnished.\nYour current objective is go to the Stormveil Castle, defeat the Godrick inside, and obtain his Great Rune."


  def goodbyeMessage =
    if this.isComplete then
      "Well done! You've obtained your first Great Rune! Continue on your path to becoming the King of Elden！"
    else if this.player.isDead then
      "A mere Tarnished dares to claim the throne..\nGame over!"
    else if this.turnCount == this.timeLimit then
      "You've wasted too much time and already given away your location..."
    else
      "Quitter!"


  def playTurn(command: String): String =
    val action = Action(command)
    val outcomeReport = action.execute(this.player)
    if outcomeReport.isDefined then
      this.turnCount += 1
      this.moveNPC()
    outcomeReport.getOrElse(s"""Unknown command: "$command".""")

end Adventure

