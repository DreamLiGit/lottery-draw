 <script setup>
 defineProps({
   result: {
     type: Object,
     required: true
   }
 })

 const emit = defineEmits(['close'])

 function close() {
   emit('close')
 }
 </script>

 <template>
   <Teleport to="body">
     <div class="modal-overlay" @click.self="close">
       <div class="modal-card" :class="[result.success ? 'is-win' : 'is-lose']">
         <button class="modal-close" @click="close" aria-label="关闭">&times;</button>

         <div class="modal-content">
           <template v-if="result.success && result.prize">
             <div class="modal-icon">{{ result.prize.icon }}</div>
             <h2 class="modal-title">恭喜中奖！</h2>
             <p class="modal-prize-name">{{ result.prize.name }}</p>
             <p class="modal-desc">{{ result.prize.description }}</p>
           </template>
           <template v-else>
             <div class="modal-icon modal-icon--lose">😅</div>
             <h2 class="modal-title">很遗憾</h2>
             <p class="modal-desc">{{ result.message }}</p>
           </template>
         </div>

         <button class="modal-action" @click="close">知道了</button>
       </div>
     </div>
   </Teleport>
 </template>

 <style scoped>
 .modal-overlay {
   position: fixed;
   inset: 0;
   z-index: 1000;
   display: flex;
   align-items: center;
   justify-content: center;
   background: rgba(30, 30, 36, 0.55);
   backdrop-filter: blur(3px);
   animation: overlay-in 0.25s ease-out;
 }

 .modal-card {
   position: relative;
   width: 92%;
   max-width: 380px;
   background: #fff;
   border-radius: 24px;
   box-shadow: 0 24px 64px rgba(30, 30, 36, 0.2);
   padding: 40px 28px 28px;
   text-align: center;
   animation: card-in 0.3s cubic-bezier(0.16, 1, 0.3, 1);
   overflow: hidden;
 }

 .modal-card::before {
   content: '';
   position: absolute;
   top: 0;
   left: 0;
   right: 0;
   height: 5px;
 }

 .modal-card.is-win::before {
   background: linear-gradient(90deg, #d4a017, #b8860b, #d4a017);
 }

 .modal-card.is-lose::before {
   background: linear-gradient(90deg, #c4b5a5, #a0928a, #c4b5a5);
 }

 .modal-close {
   position: absolute;
   top: 14px;
   right: 16px;
   width: 32px;
   height: 32px;
   border: 0;
   background: none;
   font-size: 24px;
   line-height: 1;
   color: #6b6b6b;
   cursor: pointer;
   border-radius: 50%;
   display: flex;
   align-items: center;
   justify-content: center;
   transition: background 0.15s, color 0.15s;
 }

 .modal-close:hover {
   background: #f0ece6;
   color: #1e1e24;
 }

 .modal-content {
   display: flex;
   flex-direction: column;
   align-items: center;
   gap: 6px;
 }

 .modal-icon {
   font-size: 56px;
   line-height: 1;
   margin-bottom: 8px;
   animation: icon-pop 0.4s 0.1s cubic-bezier(0.16, 1, 0.3, 1) both;
 }

 .modal-icon--lose {
   font-size: 48px;
   opacity: 0.6;
 }

 .modal-title {
   font-family: 'Outfit', 'Inter', 'Segoe UI', sans-serif;
   font-weight: 700;
   font-size: 22px;
   margin: 0;
   color: #1e1e24;
 }

 .modal-prize-name {
   font-family: 'Outfit', 'Inter', 'Segoe UI', sans-serif;
   font-weight: 600;
   font-size: 16px;
   margin: 4px 0 0;
   color: #d4a017;
 }

 .modal-desc {
   margin: 6px 0 0;
   font-size: 14px;
   color: #6b6b6b;
   line-height: 1.5;
 }

 .modal-action {
   margin-top: 24px;
   width: 100%;
   padding: 13px;
   border: 0;
   border-radius: 14px;
   background: #d62828;
   color: #fff;
   font-family: 'Outfit', 'Inter', 'Segoe UI', sans-serif;
   font-size: 16px;
   font-weight: 700;
   cursor: pointer;
   transition: background 0.15s;
 }

 .modal-action:hover {
   background: #b82222;
 }

 @keyframes overlay-in {
   from { opacity: 0; }
   to { opacity: 1; }
 }

 @keyframes card-in {
   from {
     opacity: 0;
     transform: scale(0.88) translateY(12px);
   }
   to {
     opacity: 1;
     transform: scale(1) translateY(0);
   }
 }

 @keyframes icon-pop {
   from {
     opacity: 0;
     transform: scale(0.5);
   }
   to {
     opacity: 1;
     transform: scale(1);
   }
 }

 @media (max-width: 480px) {
   .modal-card {
     padding: 32px 20px 24px;
   }
   .modal-icon {
     font-size: 46px;
   }
 }

 @media (prefers-reduced-motion: reduce) {
   .modal-overlay,
   .modal-card,
   .modal-icon {
     animation: none;
   }
 }
 </style>
