(ns service.auth
  (:require [domain.student :as student]
            [domain.event :as event]))

;; --- Helpers (abstraídos) ---

(defn hash-password [password]
  ;; abstração (ex: bcrypt depois)
  (str "hashed-" password))

(defn check-password [raw hashed]
  (= (hash-password raw) hashed))

(defn generate-token [student-id]
  ;; abstração (ex: JWT depois)
  (str "token-" student-id "-" (System/currentTimeMillis)))

;; --- Use cases ---

(defn register-student
  [input]
  (let [hashed (hash-password (:password input))
        student (student/create-student (assoc input :password hashed))]
    {:student student
     :event (event/create-event
             {:type :student_registered
              :data {:student-id (:id student)}})}))

(defn login
  [student password]
  (if (check-password password (:password student))
    (let [token (generate-token (:id student))]
      {:token token
       :event (event/create-event
               {:type :student_logged_in
                :data {:student-id (:id student)}})})
    {:error :invalid-credentials}))

(defn logout
  [student-id]
  {:event (event/create-event
           {:type :student_logged_out
            :data {:student-id student-id}})})