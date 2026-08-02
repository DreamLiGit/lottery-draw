<script setup>
    defineProps({
        prize: {
        type: Object,
        required: true
  } 
    })
</script>


<template>
    <article>
        <span class="icon">{{ prize.icon }}</span>
        <div>
            <h3>{{ prize.name }}</h3>
            <p>{{ prize.description }}</p>
        </div>
        <span class="probability">{{ prize.probability }}%</span>
    </article>
</template>