;; src/service/execution.clj

(ns service.execution
  (:require [domain.event :as event]))

(defn start-study-session [session]
  {:updated-session (assoc session
                           :status :in-progress
                           :started-at (java.time.Instant/now))
   :event (event/create-event
           {:type :study_session_started
            :data {:session-id (:id session)}})})

(defn finish-study-session [session]
  {:updated-session (assoc session
                           :status :completed
                           :ended-at (java.time.Instant/now))
   :event (event/create-event
           {:type :study_session_ended
            :data {:session-id (:id session)}})})

(defn start-pause [session]
  {:event (event/create-event
           {:type :study_session_pause_started
            :data {:session-id (:id session)}})})