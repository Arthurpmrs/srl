;; src/service/planning.clj

(ns service.planning
  (:require [domain.goal :as goal]
            [domain.study-plan :as plan]
            [domain.study-session :as session]
            [domain.event :as event]))

(defn create-goal [input]
  (let [g (goal/create-goal input)]
    {:goal g
     :event (event/create-event {:type :goal_created
                                 :data {:goal-id (:id g)}})}))

(defn create-study-plan [input]
  (let [p (plan/create-study-plan input)]
    {:study-plan p
     :event (event/create-event {:type :study_plan_created
                                 :data {:plan-id (:id p)}})}))

(defn create-study-session [input]
  (let [s (session/create-study-session input)]
    {:study-session s
     :event (event/create-event {:type :study_session_created
                                 :data {:session-id (:id s)}})}))