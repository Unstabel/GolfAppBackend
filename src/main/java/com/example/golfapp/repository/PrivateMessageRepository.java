package com.example.golfapp.repository;

import com.example.golfapp.model.PrivateMessage;
import com.example.golfapp.model.Team;
import com.example.golfapp.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PrivateMessageRepository extends JpaRepository<PrivateMessage, Long> {

    List<PrivateMessage> findByTeamAndSenderAndReceiverOrTeamAndSenderAndReceiverOrderByTimestampAsc(
            Team team,
            AppUser sender,
            AppUser receiver,
            Team team2,
            AppUser receiver2,
            AppUser sender2
    );
    


    @Query("SELECT m FROM PrivateMessage m " +
       "WHERE (m.sender = :user1 AND m.receiver = :user2) " +
       "   OR (m.sender = :user2 AND m.receiver = :user1) " +
       "ORDER BY m.timestamp ASC")
List<PrivateMessage> findConversationBetweenUsers(@Param("user1") AppUser user1,
                                                  @Param("user2") AppUser user2);


                                                  
}
