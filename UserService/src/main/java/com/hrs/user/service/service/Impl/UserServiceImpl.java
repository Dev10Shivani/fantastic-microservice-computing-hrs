package com.hrs.user.service.service.Impl;

import com.hrs.user.service.dto.userDto;
import com.hrs.user.service.entities.Hotel;
import com.hrs.user.service.entities.Rating;
import com.hrs.user.service.entities.User;
import com.hrs.user.service.exception.ResourceNotFoundException;
import com.hrs.user.service.external.services.HotelService;
import com.hrs.user.service.repository.UserRepository;
import com.hrs.user.service.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {
    UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private HotelService hotelService;

    private Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);


    public UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public User saveUser(User user) {
        String randomUserId = UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        List<User> userList = userRepository.findAll();

        //convert array into Arraylist
        userList.stream().map(user -> {
            //fetch hotel
            Rating[] ratingOfUser = restTemplate.getForObject("http://RATING-SERVICE/ratings/users/"+user.getUserId(), Rating[].class);

                //convert array into Arraylist
                List<Rating> ratings = Arrays.stream(ratingOfUser).toList();
                //fetch hotel details
                List<Rating> ratingList = ratings.stream().map(rating ->{
                    //api call to hotel servive to get the gotel
                    // http://localhost:8082/hotels/8c30fc3f-3a9b-403f-955d-7470ae9104a5
                    ResponseEntity<Hotel> hotelEntity = restTemplate.getForEntity("http://HOTEL-SERVICE/hotels/"+rating.getHotelId(), Hotel.class);
                    Hotel hotel = hotelEntity.getBody();
                    logger.info("response status code: {}",hotelEntity.getStatusCode().value());
                    //set the hotel to rating
                    rating.setHotel(hotel);
                    //return the rating
                    return rating;
                }).toList();

            user.setRatings(ratingList);
            return user;

        }).toList();

        return userList;
    }

    @Override
    public User getUser(String userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new ResourceNotFoundException("User with given id is not found on server!! : "+userId));

        //fetch rating of above user from RATING SERVICE
        //http://localhost:8083/ratings/users/74f319ad-5986-4e9c-a993-3a1fb6166909
        //RestTemplate
        /*ArrayList<Rating> ratingOfUser = restTemplate.getForObject("http://localhost:8083/ratings/users/"+user.getUserId(), ArrayList.class);
        logger.info("{}",ratingOfUser);
        //fetch hotel details
        //error resone -> fetch ratingOfUser as arraylist but that object is not converted as list completely it kept or consider as LinkedHashMap
        List<Rating> ratingList =ratingOfUser.stream().map(rating ->{
            //api call to hotel servive to get the gotel
           // http://localhost:8082/hotels/8c30fc3f-3a9b-403f-955d-7470ae9104a5
            ResponseEntity<Hotel> hotelEntity = restTemplate.getForEntity("http://localhost:8082/hotels/"+rating.getHotelId(), Hotel.class);
            Hotel hotel = hotelEntity.getBody();
            logger.info("response status code: {}",hotelEntity.getStatusCode().value());
            //set the hotel to rating
            rating.setHotel(hotel);
            //return the rating
            return  rating;
        }).toList();
        //error -> java.lang.ClassCastException: class java.util.LinkedHashMap cannot be cast to class com.hrs.user.service.entities.Rating (java.util.LinkedHashMap is in module java.base of loader 'bootstrap'; com.hrs.user.service.entities.Rating is in unnamed module of loader 'app')
        user.setRatings(ratingOfUser);
        return user;*/

        //solution
        /*Rating[] ratingOfUser = restTemplate.getForObject("http://RATING-SERVICE/ratings/users/"+user.getUserId(), Rating[].class);
        logger.info("{}",ratingOfUser);
        //convert array into Arraylist
        List<Rating> ratings = Arrays.stream(ratingOfUser).toList();
        //fetch hotel details
        List<Rating> ratingList = ratings.stream().map(rating ->{
            //api call to hotel servive to get the gotel
           // http://localhost:8082/hotels/8c30fc3f-3a9b-403f-955d-7470ae9104a5
            ResponseEntity<Hotel> hotelEntity = restTemplate.getForEntity("http://HOTEL-SERVICE/hotels/"+rating.getHotelId(), Hotel.class);
            Hotel hotel = hotelEntity.getBody();
            logger.info("response status code: {}",hotelEntity.getStatusCode().value());
            //set the hotel to rating
            rating.setHotel(hotel);
            //return the rating
            return  rating;
        }).toList();
        user.setRatings(ratingList);
        return user;*/

        //FeinClient
        Rating[] ratingOfUser = restTemplate.getForObject("http://RATING-SERVICE/ratings/users/"+user.getUserId(), Rating[].class);
        logger.info("{}",ratingOfUser);
        //convert array into Arraylist
        List<Rating> ratings = Arrays.stream(ratingOfUser).toList();
        //fetch hotel details
        List<Rating> ratingList = ratings.stream().map(rating ->{
            //api call to hotel servive to get the gotel
            // http://localhost:8082/hotels/8c30fc3f-3a9b-403f-955d-7470ae9104a5

            //--->
            Hotel hotel = hotelService.getHotel(rating.getHotelId());

            //set the hotel to rating
            rating.setHotel(hotel);
            //return the rating
            return  rating;
        }).toList();
        user.setRatings(ratingList);
        return user;
    }

    @Override
    public User updateUser(String userId, User user) {

        User userDetail = userRepository.findById(userId)
                .orElseThrow(()-> new RuntimeException("User not found"));

        userDetail.setName(user.getName());
        userDetail.setEmail(user.getEmail());
        userDetail.setAbout(user.getAbout());

        return userRepository.save(userDetail);
    }

    @Override
    public User updateUserPatch(String userId, userDto user) {

        User userDetail = userRepository.findById(userId)
                .orElseThrow(()-> new RuntimeException("User not found"));

        if(user.getName() != null) userDetail.setName(user.getName());
        if(user.getEmail() != null) userDetail.setEmail(user.getEmail());
        if(user.getAbout() != null) userDetail.setAbout(user.getAbout());

        return userRepository.save(userDetail);
    }

    @Override
    public void removeUser(String userId) {

        User userDetail = userRepository.findById(userId)
                .orElseThrow(()-> new RuntimeException("User not found"));

        userRepository.delete(userDetail);
    }
}
