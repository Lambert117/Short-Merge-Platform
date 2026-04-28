package com.shortdrama.storyvideo.service;

import com.shortdrama.storyvideo.dto.CreateProjectRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class ProjectServiceTests {

    @Autowired
    private ProjectService projectService;

    @Test
    void createsProjectForCurrentUser() {
        CreateProjectRequest request = new CreateProjectRequest(
                "外卖员逆袭",
                "一个外卖员意外继承千亿集团",
                "都市",
                "爽文",
                12,
                60,
                "9:16"
        );

        var response = projectService.createProject(request, 1L);

        assertThat(response.id()).isNotNull();
        assertThat(response.title()).isEqualTo("外卖员逆袭");
        assertThat(projectService.listProjects(1L)).hasSize(1);
    }
}
