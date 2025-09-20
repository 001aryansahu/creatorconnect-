-- Insert sample users
INSERT INTO users (email, password, role, name, created_at) VALUES
('brand1@example.com', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'BRAND', 'Tech Innovations', CURRENT_TIMESTAMP),
('brand2@example.com', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'BRAND', 'Eco Lifestyle', CURRENT_TIMESTAMP),
('creator1@example.com', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'CREATOR', 'Alex Tech', CURRENT_TIMESTAMP),
('creator2@example.com', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'CREATOR', 'Fitness Journey', CURRENT_TIMESTAMP),
('creator3@example.com', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'CREATOR', 'Food Explorer', CURRENT_TIMESTAMP);

-- Insert sample brands
INSERT INTO brands (user_id, company_name, industry, company_website, company_description, location, logo_url, created_at) VALUES
(1, 'Tech Innovations', 'Technology', 'https://techinnovations.com', 'Leading technology company specializing in innovative gadgets and software solutions.', 'San Francisco, CA', '/uploads/tech_innovations_logo.png', CURRENT_TIMESTAMP),
(2, 'Eco Lifestyle', 'Fashion', 'https://ecolifestyle.com', 'Sustainable fashion brand committed to eco-friendly practices and ethical manufacturing.', 'New York, NY', '/uploads/eco_lifestyle_logo.png', CURRENT_TIMESTAMP);

-- Insert sample creators (without location field)
INSERT INTO creators (user_id, nickname, category, bio, website, instagram_handle, instagram_followers, youtube_channel, youtube_subscribers, tiktok_handle, tiktok_followers, twitter_handle, twitter_followers, rate_per_post, content_tags, profile_photo_url, portfolio_images, created_at) VALUES
(3, 'Alex Tech', 'Technology', 'Tech reviewer and gadget enthusiast. I create in-depth reviews and tutorials for the latest tech products.', 'https://alextech.com', 'alextech', 75000, 'AlexTechReviews', 120000, 'alextech', 50000, 'alextech', 35000, '$1000-$2000', 'gadgets,reviews,tutorials', '/uploads/alex_profile.jpg', '/uploads/alex_portfolio1.jpg,/uploads/alex_portfolio2.jpg', CURRENT_TIMESTAMP),
(4, 'Fitness Journey', 'Fitness', 'Certified fitness trainer sharing workout routines, nutrition tips, and wellness advice for a balanced lifestyle.', 'https://fitnessjourney.com', 'fitnessjourney', 150000, 'FitnessJourney', 200000, 'fitnessjourney', 300000, 'fitnessjourney', 80000, '$1500-$3000', 'fitness,nutrition,wellness', '/uploads/fitness_profile.jpg', '/uploads/fitness_portfolio1.jpg,/uploads/fitness_portfolio2.jpg', CURRENT_TIMESTAMP),
(5, 'Food Explorer', 'Food', 'Culinary enthusiast exploring diverse cuisines and sharing easy-to-follow recipes for home cooks.', 'https://foodexplorer.com', 'foodexplorer', 95000, 'FoodExplorer', 180000, 'foodexplorer', 250000, 'foodexplorer', 45000, '$800-$1500', 'recipes,cooking,foodie', '/uploads/food_profile.jpg', '/uploads/food_portfolio1.jpg,/uploads/food_portfolio2.jpg', CURRENT_TIMESTAMP);

-- Insert sample campaigns
INSERT INTO campaigns (brand_id, campaign_name, campaign_description, campaign_objective, campaign_budget, campaign_deadline, campaign_duration, content_type, content_requirements, target_audience, target_platforms, creator_requirements, tags, status, image_url, created_at) VALUES
(1, 'New Smartphone Launch', 'Promote our latest smartphone model highlighting its innovative features and user experience.', 'Product Launch', '$5000-$10000', '2023-12-31', '2 weeks', 'Video Review, Instagram Posts', 'Create an unboxing video and detailed review of our new smartphone. Include key features and your honest opinion.', '18-35, Tech Enthusiasts', 'YouTube, Instagram, TikTok', 'Tech creators with at least 50K followers. Experience with smartphone reviews preferred.', 'technology,smartphone,gadgets', 'ACTIVE', '/uploads/smartphone_campaign.jpg', CURRENT_TIMESTAMP),
(2, 'Sustainable Fashion Collection', 'Showcase our new eco-friendly clothing line made from recycled materials.', 'Brand Awareness', '$3000-$7000', '2023-11-30', '1 month', 'Instagram Posts, Stories', 'Create stylish outfit combinations using our sustainable collection. Highlight the eco-friendly aspects of the products.', '18-40, Fashion Conscious, Environmentally Aware', 'Instagram, TikTok', 'Fashion or lifestyle creators with at least 30K followers. Interest in sustainable living.', 'fashion,sustainable,eco-friendly', 'ACTIVE', '/uploads/fashion_campaign.jpg', CURRENT_TIMESTAMP);
