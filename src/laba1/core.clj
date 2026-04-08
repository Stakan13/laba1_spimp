(ns laba1.core
  (:gen-class))

(defn sum
  [coll]
  (cond
    (nil? coll) 0
    (number? coll) coll
    (coll? coll) (reduce + 0 (map sum coll))
    :else 0))

(defn -main []
  (println "Тест")
  (println "[1 2 3] -" (sum [1 2 3]))
  (println "[1 [2 3] 4] -" (sum [1 [2 3] 4]))
  (println "[1 [2 [3 4]] 5] -" (sum [1 [2 [3 4]] 5]))
)

