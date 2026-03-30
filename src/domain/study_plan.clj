;; src/domain/study_plan.clj

(ns domain.study-plan)

(defn create-study-plan
  [{:keys [title start-date end-date]}]
  {:id (random-uuid)
   :title title
   :start-date start-date
   :end-date end-date})