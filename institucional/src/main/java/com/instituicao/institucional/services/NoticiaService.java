package com.instituicao.institucional.services;

import com.instituicao.institucional.dto.NoticiaDTO;
import com.instituicao.institucional.models.Noticia;
import com.instituicao.institucional.repositories.CategoriaNoticiaRepository;
import com.instituicao.institucional.repositories.NoticiaRepository;
import com.instituicao.institucional.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lombok.*;

@Service
public class NoticiaService {
    @Autowired
    private NoticiaRepository noticiaRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoriaNoticiaRepository categoriaNoticiaRepository;

    @Transactional
    public Noticia criarNoticia(NoticiaDTO dto) {
        if(noticiaRepository.findBySlug(dto.getSlug()).isPresent()) {
            throw new RuntimeException("Slug já existe!");
        }
    }

}
