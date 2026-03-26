package com.example.helloworld;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(InfoController.class)
class InfoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private InfoService infoService;

    @Test
    @DisplayName("GET /info returns 200 and the value from InfoService")
    void info_returns200AndCurrentDateTime() throws Exception {
        when(infoService.getCurrentDateTime()).thenReturn("2026-03-26 16:00:00");

        mockMvc.perform(get("/info"))
                .andExpect(status().isOk())
                .andExpect(content().string("2026-03-26 16:00:00"));
    }
}
