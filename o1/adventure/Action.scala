package o1.adventure


class Action(input: String):

  private val commandText = input.trim.toLowerCase
  private val verb        = commandText.takeWhile( _ != ' ' )
  private val modifiers   = commandText.drop(verb.length).trim

  def execute(actor: Player): Option[String] =
    this.verb match
      case "go"        => Some(actor.go(this.modifiers))
      case "rest"      => Some(actor.rest())
      case "quit"      => Some(actor.quit())
      case "inventory" => Some(actor.inventory)
      case "get"       => Some(actor.get(this.modifiers))
      case "drop"      => Some(actor.drop(this.modifiers))
      case "examine"   => Some(actor.examine(this.modifiers))
      case "use"       => Some(actor.use(this.modifiers))
      case "observe"   => Some(actor.observe(this.modifiers))
      case "talk"      => Some(actor.talk(this.modifiers))
      case "fight"     => Some(actor.fight(this.modifiers))
      case "help"      => Some(actor.help())
      case other       => None

  override def toString = s"$verb (modifiers: $modifiers)"

end Action

