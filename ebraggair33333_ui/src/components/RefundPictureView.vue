<template> 


    <div>
        <div class="row card-container">
            <div class="col refund-card" v-for="refund in refunds" :key="refund.refundId">
                <div class="refund-info">
                
                         <div class="refund-image">
                            <img :src="require('@/assets/a01.png')" alt="Refund image" class="refund-img" />
                        </div>

        		<div class="refund-name"><a :href="'#refund/' +  refund.refundId"  target="_blank" class="refund-link">{{ refund.refundAmount }}</a></div>
		  	        		<div class="refund-detail">{{ refund.refundDate }}</div>
	  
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
        refunds: Array,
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

.refund-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.refund-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.refund-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.refund-info {
    margin-top: 0px;
}

.refund-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.refund-details p {
    margin-top: 0px;
    text-align: left;
}

.refund-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.refund-image {
	height: 200px;

}

.refund-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
