;; src/service/evaluation.clj

(ns service.evaluation)

(defn compute-feedback
  [events study-plan]
  ;; lógica para computar os feedbacks com base nos eventos ...
  {:study-plan-id (:id study-plan)
   :total-sessions (count (filter #(= (:type %) :study_session_completed) events))
   :consistency-score 0.8
   :completion-rate 0.75})

(defn export-feedback
  [feedback]
  feedback)