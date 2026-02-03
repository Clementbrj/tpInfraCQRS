package org.example.command;

import org.springframework.data.jpa.repository.JpaRepository;

interface OrderCommandRepository extends JpaRepository<OrderCommand, Long> {}
