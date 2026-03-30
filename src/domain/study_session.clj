;; src/domain/study_session.clj

(ns domain.study-session)

(defn create-study-session
  [{:keys [strategy planned-start planned-end]}]
  {:id (random-uuid)
   :strategy strategy
   :planned-start planned-start
   :planned-end planned-end
   :status :due})