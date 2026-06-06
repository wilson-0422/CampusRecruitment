package com.recruit.config;

import com.recruit.model.*;
import com.recruit.repository.*;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class DataInitializer {

    private final CompanyRepository companyRepository;
    private final JobRepository jobRepository;
    private final StudentRepository studentRepository;
    private final ResumeRepository resumeRepository;
    private final ApplicationRepository applicationRepository;
    private final InterviewRepository interviewRepository;
    private final OfferRepository offerRepository;

    public DataInitializer(CompanyRepository companyRepository, JobRepository jobRepository,
                           StudentRepository studentRepository, ResumeRepository resumeRepository,
                           ApplicationRepository applicationRepository, InterviewRepository interviewRepository,
                           OfferRepository offerRepository) {
        this.companyRepository = companyRepository;
        this.jobRepository = jobRepository;
        this.studentRepository = studentRepository;
        this.resumeRepository = resumeRepository;
        this.applicationRepository = applicationRepository;
        this.interviewRepository = interviewRepository;
        this.offerRepository = offerRepository;
    }

    @PostConstruct
    public void init() {
        Company c1 = new Company();
        c1.setName("字节跳动科技有限公司");
        c1.setIndustry("互联网/科技");
        c1.setScale("10000人以上");
        c1.setAddress("北京市海淀区");
        c1.setDescription("全球领先的科技公司，旗下拥有抖音、今日头条等产品");
        c1.setContactPhone("010-88888888");
        c1.setContactEmail("hr@bytedance.com");
        c1.setStatus("ACTIVE");
        companyRepository.save(c1);

        Company c2 = new Company();
        c2.setName("阿里巴巴集团");
        c2.setIndustry("电子商务/云计算");
        c2.setScale("10000人以上");
        c2.setAddress("浙江省杭州市");
        c2.setDescription("全球领先的电子商务和云计算公司");
        c2.setContactPhone("0571-88888888");
        c2.setContactEmail("hr@alibaba-inc.com");
        c2.setStatus("ACTIVE");
        companyRepository.save(c2);

        Company c3 = new Company();
        c3.setName("华为技术有限公司");
        c3.setIndustry("通信/电子");
        c3.setScale("10000人以上");
        c3.setAddress("广东省深圳市");
        c3.setDescription("全球领先的ICT基础设施和智能终端提供商");
        c3.setContactPhone("0755-88888888");
        c3.setContactEmail("career@huawei.com");
        c3.setStatus("ACTIVE");
        companyRepository.save(c3);

        Job j1 = new Job();
        j1.setTitle("Java后端开发工程师");
        j1.setCompany(c1);
        j1.setDepartment("技术部");
        j1.setCategory("技术研发");
        j1.setLocation("北京");
        j1.setDescription("参与公司核心业务系统的后端设计和开发工作。");
        j1.setRequirement("1. 计算机相关专业本科及以上学历\n2. 熟悉Java、Spring Boot框架\n3. 了解MySQL、Redis等数据库");
        j1.setSalaryMin(new BigDecimal("15000"));
        j1.setSalaryMax(new BigDecimal("30000"));
        j1.setHeadcount(5);
        j1.setEducation("本科及以上");
        j1.setStatus("OPEN");
        j1.setPublishDate(LocalDate.now().minusDays(7));
        jobRepository.save(j1);

        Job j2 = new Job();
        j2.setTitle("前端开发工程师");
        j2.setCompany(c2);
        j2.setDepartment("基础平台部");
        j2.setCategory("技术研发");
        j2.setLocation("杭州");
        j2.setDescription("负责公司内部管理平台的前端开发工作。");
        j2.setRequirement("1. 计算机相关专业本科及以上学历\n2. 熟悉HTML/CSS/JavaScript\n3. 了解React或Vue框架");
        j2.setSalaryMin(new BigDecimal("12000"));
        j2.setSalaryMax(new BigDecimal("25000"));
        j2.setHeadcount(3);
        j2.setEducation("本科及以上");
        j2.setStatus("OPEN");
        j2.setPublishDate(LocalDate.now().minusDays(5));
        jobRepository.save(j2);

        Job j3 = new Job();
        j3.setTitle("AI算法工程师");
        j3.setCompany(c3);
        j3.setDepartment("AI研究院");
        j3.setCategory("人工智能");
        j3.setLocation("深圳");
        j3.setDescription("参与大语言模型和计算机视觉方向的研究与开发。");
        j3.setRequirement("1. 计算机或数学相关专业硕士及以上\n2. 熟悉Python、PyTorch/TensorFlow\n3. 有相关论文发表优先");
        j3.setSalaryMin(new BigDecimal("25000"));
        j3.setSalaryMax(new BigDecimal("50000"));
        j3.setHeadcount(2);
        j3.setEducation("硕士及以上");
        j3.setStatus("OPEN");
        j3.setPublishDate(LocalDate.now().minusDays(3));
        jobRepository.save(j3);

        Student s1 = new Student();
        s1.setName("张明");
        s1.setStudentNo("2024001001");
        s1.setGender("男");
        s1.setUniversity("清华大学");
        s1.setMajor("计算机科学与技术");
        s1.setEducation("本科");
        s1.setGraduationYear(2024);
        s1.setPhone("13800001001");
        s1.setEmail("zhangming@tsinghua.edu.cn");
        s1.setStatus("SEEKING");
        studentRepository.save(s1);

        Student s2 = new Student();
        s2.setName("李华");
        s2.setStudentNo("2024001002");
        s2.setGender("女");
        s2.setUniversity("北京大学");
        s2.setMajor("软件工程");
        s2.setEducation("硕士");
        s2.setGraduationYear(2024);
        s2.setPhone("13800001002");
        s2.setEmail("lihua@pku.edu.cn");
        s2.setStatus("SEEKING");
        studentRepository.save(s2);

        Resume r1 = new Resume();
        r1.setStudent(s1);
        r1.setContent("教育背景：清华大学 计算机科学与技术本科\n项目经验：参与开发分布式存储系统\n技能：Java、Python、Spring Boot、MySQL、Redis\n实习经历：某互联网公司后端开发实习");
        r1.setFileName("张明_简历.pdf");
        r1.setUpdateTime(LocalDateTime.now().minusDays(2));
        resumeRepository.save(r1);

        Application a1 = new Application();
        a1.setJob(j1);
        a1.setStudent(s1);
        a1.setResume(r1);
        a1.setApplyTime(LocalDateTime.now().minusDays(1));
        a1.setStatus("SUBMITTED");
        applicationRepository.save(a1);

        Interview iv1 = new Interview();
        iv1.setApplication(a1);
        iv1.setInterviewer("王经理");
        iv1.setInterviewType("视频面试");
        iv1.setScheduledTime(LocalDateTime.now().plusDays(3));
        iv1.setLocation("腾讯会议");
        iv1.setDescription("请提前10分钟上线等待");
        iv1.setStatus("SCHEDULED");
        interviewRepository.save(iv1);
    }
}