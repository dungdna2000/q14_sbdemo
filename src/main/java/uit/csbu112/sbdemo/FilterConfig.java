package uit.csbu112.sbdemo;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {

    public FilterRegistrationBean<AuthFilter> authFilter() {
        FilterRegistrationBean<AuthFilter> regBean = new FilterRegistrationBean<>();
            
        regBean.setFilter(new AuthFilter());
        regBean.addUrlPatterns("/*");
        regBean.setOrder(1);
            
        return regBean;    
    }
}
