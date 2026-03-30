;; src/domain/student.clj

(ns domain.student)

(defn create-student
  [{:keys [first-name last-name birth-date email password]}]
  {:id (random-uuid)
   :first-name first-name
   :last-name last-name
   :birth-date birth-date
   :email email
   :password password})