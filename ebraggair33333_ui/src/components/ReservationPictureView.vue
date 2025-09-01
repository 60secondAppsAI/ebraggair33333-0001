<template> 


    <div>
        <div class="row card-container">
            <div class="col reservation-card" v-for="reservation in reservations" :key="reservation.reservationId">
                <div class="reservation-info">
                
                         <div class="reservation-image">
                            <img :src="require('@/assets/a01.png')" alt="Reservation image" class="reservation-img" />
                        </div>

        		<div class="reservation-name"><a :href="'#reservation/' +  reservation.reservationId"  target="_blank" class="reservation-link">{{ reservation.status }}</a></div>
		  	        		<div class="reservation-detail">{{ reservation.modificationDate }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        reservations: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.reservation-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.reservation-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.reservation-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.reservation-info {
    margin-top: 0px;
}

.reservation-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.reservation-details p {
    margin-top: 0px;
    text-align: left;
}

.reservation-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.reservation-image {
	height: 200px;

}

.reservation-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
