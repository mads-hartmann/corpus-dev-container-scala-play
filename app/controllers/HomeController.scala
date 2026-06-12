package controllers

import javax.inject._
import play.api.libs.json.Json
import play.api.mvc._

@Singleton
class HomeController @Inject() (val controllerComponents: ControllerComponents) extends BaseController {
  def index: Action[AnyContent] = Action {
    Ok("Hello from Scala Play")
  }

  def healthz: Action[AnyContent] = Action {
    Ok(Json.obj("status" -> "ok", "framework" -> "play"))
  }
}
