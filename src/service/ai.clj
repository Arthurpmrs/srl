;; src/service/ai.clj

(ns service.ai)

(defn compute-recommendation
  [events study-plan]
  ;; lógica abstrata de recomendação (com base nos events)
  {:study-plan-id (:id study-plan)
   :suggestions ["Revise conteúdos anteriores"
                 "Aumente sessões de exercícios"
                 "Reduza pausas longas"]})