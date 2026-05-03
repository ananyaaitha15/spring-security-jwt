package com.webApp.springSec.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration//tells spring that it is configuration class and follow this configuration instead of default
@EnableWebSecurity //tells spring that dont go with default filter chain follow this
public class SecurityConfig {

    @Autowired
    UserDetailsService userDetailsService;

    @Autowired
    JwtFilter jwtFilter;

    @Bean//spring searches for bean of this type
//we used bean because this method returns object of type securityfilterchain so we r telling spring to handle this object 
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        return http
                    .csrf(customizer->customizer.disable())//disbales csrf token
                    .authorizeHttpRequests(request->request
                        .requestMatchers("/login","/register")
                        .permitAll()//for above 2request(public) it is permitted rest all are authenticated
                        .anyRequest().authenticated())//here by default every request is authenticated but we can keep some req opensource
                    .httpBasic(Customizer.withDefaults())
                    .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                    .addFilterBefore(jwtFilter,UsernamePasswordAuthenticationFilter.class)//before spring check username/password login filter run jwtfilter
                    .build();
    }
        // http.csrf(customizer->customizer.disable());//disable csrf
        // http.authorizeHttpRequests(request->request.anyRequest().authenticated());//providing authentication for every request
        // // http.formLogin(Customizer.withDefaults());//pickup deafult and form login 
        // // but in postman we will get xml as response even though status is ok
        // http.httpBasic(Customizer.withDefaults());//to enable login from postman 

        // //this will make http stateless and creates new session id for every request but if we use formlogin
        // //we have to enter data everytime but works for postman
        // http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        // // Customizer<CsrfConfigurer<HttpSecurity>>cust=new Customizer<CsrfConfigurer<HttpSecurity>>() {
        // //     @Override
        // //     public void customize(CsrfConfigurer<HttpSecurity> t) {
        // //         t.disable();
        // //   }
        // // };
        // // http.csrf(cust);
        // return http.build();

        // @Bean //not ok bz hardcoded values are there we want this coming from database
        // public UserDetailsService userDetailsService(){
        //     UserDetails user1= User
        //                     .withDefaultPasswordEncoder()
        //                     .username("nani")
        //                     .password("1234")
        //                     .roles("user")
        //                     .build();

        //     UserDetails user2=User
        //                     .withDefaultPasswordEncoder()
        //                     .username("bunty")
        //                     .password("1234")
        //                     .roles("Admin")
        //                     .build();
        //     return new InMemoryUserDetailsManager(user1,user2);
        // }
    
        @Bean
        public AuthenticationProvider authenticationProvider(){
            DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
            provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
            return provider;
        }

        @Bean 
        public AuthenticationManager authenticationManager(AuthenticationConfiguration config){
            return config.getAuthenticationManager();
        }
        
}
