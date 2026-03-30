;; src/domain/event.clj

(ns domain.event)

(defn create-event
  [{:keys [type data]}]
  {:id (random-uuid)
   :type type
   :created-at (java.time.Instant/now)
   :related-data data})