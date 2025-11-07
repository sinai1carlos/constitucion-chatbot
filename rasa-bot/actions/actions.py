# This files contains your custom actions which can be used to run
# custom Python code.
#
# See this guide on how to implement these action:
# https://rasa.com/docs/rasa/custom-actions


# This is a simple example for a custom action which utters "Hello World!"

# from typing import Any, Text, Dict, List
#
# from rasa_sdk import Action, Tracker
# from rasa_sdk.executor import CollectingDispatcher
#
#
# class ActionHelloWorld(Action):
#
#     def name(self) -> Text:
#         return "action_hello_world"
#
#     def run(self, dispatcher: CollectingDispatcher,
#             tracker: Tracker,
#             domain: Dict[Text, Any]) -> List[Dict[Text, Any]]:
#
#         dispatcher.utter_message(text="Hello World!")
#
#         return []

import requests
import logging
from typing import Any, Text, Dict, List
from rasa_sdk import Action, Tracker
from rasa_sdk.executor import CollectingDispatcher
from rasa_sdk.events import SlotSet

logger = logging.getLogger(__name__)

class ActionBuscarArticulo(Action):
    def name(self) -> Text:
        return "action_buscar_articulo"

    def run(self, dispatcher: CollectingDispatcher,
            tracker: Tracker,
            domain: Dict[Text, Any]) -> List[Dict[Text, Any]]:
        
        articulo = tracker.get_slot("articulo")
        if not articulo:
            dispatcher.utter_message(text="¿Qué artículo de la constitución quieres consultar?")
            return []

        try:
            # Normalizar número de artículo
            if articulo.isdigit():
                articulo = f"Art {articulo}"
            
            # Llamar a tu API Spring Boot
            response = requests.get(f"http://localhost:8082/api/articles/{articulo}")
            
            if response.status_code == 200:
                data = response.json()
                mensaje = f"📖 **Artículo {data['articleNumber']}**: {data['title']}\n\n"
                mensaje += f"{data['content']}\n\n"
                mensaje += f"**Capítulo**: {data['chapter']}\n"
                if data.get('tags'):
                    mensaje += f"**Tags**: {', '.join(data['tags'])}"
                
                dispatcher.utter_message(text=mensaje)
            else:
                dispatcher.utter_message(text=f"No encontré el artículo {articulo}")
                
        except Exception as e:
            logger.error(f"Error buscando artículo: {e}")
            dispatcher.utter_message(text="Hubo un error al buscar el artículo")

        return []

class ActionBuscarPorContenido(Action):
    def name(self) -> Text:
        return "action_buscar_por_contenido"

    def run(self, dispatcher: CollectingDispatcher,
            tracker: Tracker,
            domain: Dict[Text, Any]) -> List[Dict[Text, Any]]:
        
        termino = tracker.get_slot("termino")
        if not termino:
            dispatcher.utter_message(text="¿Qué término quieres buscar en la constitución?")
            return []

        try:
            response = requests.get(f"http://localhost:8082/api/articles/search?query={termino}")
            
            if response.status_code == 200:
                articulos = response.json()
                if articulos:
                    mensaje = f"🔍 Encontré {len(articulos)} artículo(s) sobre '{termino}':\n\n"
                    for art in articulos[:3]:  # Mostrar máximo 3
                        mensaje += f"• **Artículo {art['articleNumber']}**: {art['title']}\n"
                    
                    dispatcher.utter_message(text=mensaje)
                else:
                    dispatcher.utter_message(text=f"No encontré artículos sobre '{termino}'")
                    
        except Exception as e:
            logger.error(f"Error buscando por contenido: {e}")
            dispatcher.utter_message(text="Hubo un error en la búsqueda")

        return []

class ActionBuscarPorCapitulo(Action):
    def name(self) -> Text:
        return "action_buscar_por_capitulo"

    def run(self, dispatcher: CollectingDispatcher,
            tracker: Tracker,
            domain: Dict[Text, Any]) -> List[Dict[Text, Any]]:
        
        capitulo = tracker.get_slot("capitulo")
        if not capitulo:
            dispatcher.utter_message(text="¿De qué capítulo quieres ver los artículos?")
            return []

        try:
            response = requests.get(f"http://localhost:8082/api/articles/chapter/{capitulo}")
            
            if response.status_code == 200:
                articulos = response.json()
                if articulos:
                    mensaje = f"📚 Artículos del capítulo '{capitulo}':\n\n"
                    for art in articulos:
                        mensaje += f"• **Artículo {art['articleNumber']}**: {art['title']}\n"
                    
                    dispatcher.utter_message(text=mensaje)
                else:
                    dispatcher.utter_message(text=f"No encontré artículos en el capítulo '{capitulo}'")
                    
        except Exception as e:
            logger.error(f"Error buscando por capítulo: {e}")
            dispatcher.utter_message(text="Hubo un error al buscar el capítulo")

        return []