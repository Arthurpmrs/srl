;; src/domain/goal.clj

(ns domain.goal)

(defn create-goal
  [{:keys [title description goal-type]}]
  {:id (random-uuid)
   :title title
   :description description
   :goal-type goal-type
   :rating 0})