<template> 


    <div>
        <div class="row card-container">
            <div class="col cancellationPolicy-card" v-for="cancellationPolicy in cancellationPolicys" :key="cancellationPolicy.cancellationPolicyId">
                <div class="cancellationPolicy-info">
                
                         <div class="cancellationPolicy-image">
                            <img :src="require('@/assets/a01.png')" alt="CancellationPolicy image" class="cancellationPolicy-img" />
                        </div>

        		<div class="cancellationPolicy-name"><a :href="'#cancellationPolicy/' +  cancellationPolicy.cancellationPolicyId"  target="_blank" class="cancellationPolicy-link">{{ cancellationPolicy.policyDetails }}</a></div>
		  	  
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
        cancellationPolicys: Array,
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

.cancellationPolicy-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.cancellationPolicy-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.cancellationPolicy-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.cancellationPolicy-info {
    margin-top: 0px;
}

.cancellationPolicy-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.cancellationPolicy-details p {
    margin-top: 0px;
    text-align: left;
}

.cancellationPolicy-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.cancellationPolicy-image {
	height: 200px;

}

.cancellationPolicy-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
