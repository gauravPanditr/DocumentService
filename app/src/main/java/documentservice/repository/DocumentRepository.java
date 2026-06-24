package documentservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import documentservice.Entity.Document;

@Repository
public interface DocumentRepository
extends JpaRepository<Document, Long> {

List<Document> findByClaimId(Long claimId);

}