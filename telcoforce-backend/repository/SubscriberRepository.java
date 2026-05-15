package com.mine.telcoforce.repository;

import com.mine.telcoforce.model.Subscriber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;




@Repository
public interface SubscriberRepository extends JpaRepository<Subscriber, Long>{

}
